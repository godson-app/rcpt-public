# Sample Code

This folder contains small, representative snippets that reflect the engineering direction of RCPT.

These files are intentionally scoped as showcase material rather than copied application modules. The goal is to demonstrate how OCR output can move through preprocessing, parsing, and structured storage concerns in an offline Android pipeline.

## Included examples

- `receipt_parser_example.kt`
  Kotlin example showing rule-based extraction of merchant, date, tax, and total from noisy OCR lines.
- `ocr_pipeline_outline.kt`
  High-level pipeline outline showing how image preprocessing, OCR, parsing, and local persistence fit together.
- `sample_ocr_output.txt`
  Example OCR text block with realistic formatting noise.
- `sample_structured_output.json`
  Example of the structured data model produced after parsing.

