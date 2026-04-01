# Architecture Overview

## Pipeline summary

RCPT follows a sequential on-device document processing pipeline:

`Camera Input -> Image Preprocessing -> OCR Pipeline -> Text Parsing -> Structured Data Output -> SQLite Storage`

## Diagram description

Use the following blocks and arrows when converting this into a visual architecture diagram:

1. **Camera Input**
   Captures a receipt image from the device camera or imports an existing image.

2. **Image Preprocessing**
   Normalizes the input image before OCR.
   Suggested preprocessing steps:
   - orientation correction
   - perspective adjustment
   - grayscale conversion
   - thresholding or contrast enhancement
   - resizing and noise reduction

3. **OCR Pipeline**
   Runs on-device text detection and text recognition using PaddleOCR and TensorFlow Lite components.
   Output:
   - recognized text blocks
   - line-level text candidates
   - positional metadata when available

4. **Text Parsing**
   Converts OCR output into structured candidate fields.
   Typical operations:
   - line cleanup
   - token normalization
   - regex and heuristic matching
   - date and currency extraction
   - total and subtotal candidate ranking

5. **Structured Data Output**
   Maps parsed fields into a receipt domain model.
   Example fields:
   - merchant name
   - transaction date
   - subtotal
   - tax
   - total
   - line items

6. **Local Database Storage**
   Saves the structured receipt record in SQLite for offline access, history, and future review workflows.

## Diagram layout suggestion

Use a left-to-right flow with one box per stage:

- Camera Input
- Image Preprocessing
- OCR Pipeline
- Text Parsing
- Structured Data Output
- Local Database Storage

Add optional small side notes beneath these boxes:

- under **Image Preprocessing**: "quality normalization"
- under **OCR Pipeline**: "on-device inference"
- under **Text Parsing**: "rules + heuristics"
- under **Local Database Storage**: "offline persistence"

## Data flow notes

- The preprocessing stage should be shown as improving OCR readability rather than as a separate user-facing feature.
- The parsing stage should be shown as distinct from OCR, since recognition and structured extraction are separate engineering concerns.
- SQLite should appear at the end of the pipeline to reflect local persistence after extraction, not as an intermediate dependency.

