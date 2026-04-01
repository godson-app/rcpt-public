package showcase.sample

data class ReceiptCapture(val imagePath: String)
data class OcrLine(val text: String, val confidence: Float)
data class ReceiptRecord(
    val merchantName: String?,
    val transactionDate: String?,
    val subtotal: Double?,
    val tax: Double?,
    val total: Double?
)

interface ImagePreprocessor {
    fun prepare(capture: ReceiptCapture): ReceiptCapture
}

interface OcrEngine {
    fun recognize(capture: ReceiptCapture): List<OcrLine>
}

interface ReceiptStore {
    fun save(record: ReceiptRecord)
}

class ReceiptProcessingPipeline(
    private val imagePreprocessor: ImagePreprocessor,
    private val ocrEngine: OcrEngine,
    private val receiptStore: ReceiptStore
) {
    fun process(capture: ReceiptCapture): ReceiptRecord {
        val preparedImage = imagePreprocessor.prepare(capture)
        val ocrLines = ocrEngine.recognize(preparedImage)
        val parsed = ReceiptParserExample.parse(ocrLines.map { it.text })

        val record = ReceiptRecord(
            merchantName = parsed.merchantName,
            transactionDate = parsed.transactionDate,
            subtotal = parsed.subtotal,
            tax = parsed.tax,
            total = parsed.total
        )

        receiptStore.save(record)
        return record
    }
}

