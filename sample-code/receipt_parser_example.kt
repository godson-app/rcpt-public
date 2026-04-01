package showcase.sample

import java.time.LocalDate

data class ParsedReceipt(
    val merchantName: String?,
    val transactionDate: String?,
    val subtotal: Double?,
    val tax: Double?,
    val total: Double?
)

object ReceiptParserExample {
    private val totalRegex = Regex("""\bTOTAL\b[:\s]*([0-9]+[.,][0-9]{2})""", RegexOption.IGNORE_CASE)
    private val subtotalRegex = Regex("""\bSUBTOTAL\b[:\s]*([0-9]+[.,][0-9]{2})""", RegexOption.IGNORE_CASE)
    private val taxRegex = Regex("""\bTAX\b[:\s]*([0-9]+[.,][0-9]{2})""", RegexOption.IGNORE_CASE)
    private val dateRegex = Regex("""\b(\d{4}[-/]\d{2}[-/]\d{2}|\d{2}[-/]\d{2}[-/]\d{4})\b""")

    fun parse(ocrLines: List<String>): ParsedReceipt {
        val cleaned = ocrLines
            .map(::normalizeLine)
            .filter { it.isNotBlank() }

        val merchantName = cleaned.firstOrNull { line ->
            line.length > 3 && !line.any(Char::isDigit)
        }

        val transactionDate = cleaned
            .firstNotNullOfOrNull { line -> dateRegex.find(line)?.value }
            ?.let(::normalizeDate)

        val subtotal = cleaned.extractAmount(subtotalRegex)
        val tax = cleaned.extractAmount(taxRegex)
        val total = cleaned.extractAmount(totalRegex)
            ?: cleaned.findFallbackLargestAmount()

        return ParsedReceipt(
            merchantName = merchantName,
            transactionDate = transactionDate,
            subtotal = subtotal,
            tax = tax,
            total = total
        )
    }

    private fun normalizeLine(line: String): String {
        return line
            .replace("|", "I")
            .replace(Regex("""\s+"""), " ")
            .trim()
    }

    private fun List<String>.extractAmount(regex: Regex): Double? {
        return firstNotNullOfOrNull { line ->
            regex.find(line)
                ?.groupValues
                ?.getOrNull(1)
                ?.replace(",", ".")
                ?.toDoubleOrNull()
        }
    }

    private fun List<String>.findFallbackLargestAmount(): Double? {
        return flatMap { line ->
            Regex("""([0-9]+[.,][0-9]{2})""")
                .findAll(line)
                .mapNotNull { it.value.replace(",", ".").toDoubleOrNull() }
                .toList()
        }.maxOrNull()
    }

    private fun normalizeDate(rawDate: String): String {
        return when {
            rawDate.matches(Regex("""\d{4}-\d{2}-\d{2}""")) -> rawDate
            rawDate.matches(Regex("""\d{4}/\d{2}/\d{2}""")) -> rawDate.replace("/", "-")
            rawDate.matches(Regex("""\d{2}/\d{2}/\d{4}""")) -> {
                val parts = rawDate.split("/")
                LocalDate.of(parts[2].toInt(), parts[1].toInt(), parts[0].toInt()).toString()
            }
            rawDate.matches(Regex("""\d{2}-\d{2}-\d{4}""")) -> {
                val parts = rawDate.split("-")
                LocalDate.of(parts[2].toInt(), parts[1].toInt(), parts[0].toInt()).toString()
            }
            else -> rawDate
        }
    }
}

