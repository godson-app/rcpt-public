# RCPT - Offline AI Receipt Scanner

**Repository description:** Android project exploring on-device OCR and structured receipt data extraction without cloud processing.

**GitHub tagline:** Offline-first Android receipt scanning with on-device OCR, parsing, and local structured storage

## Project overview

RCPT is an Android application that explores how far receipt understanding can be pushed on-device. The project combines document capture, image preprocessing, OCR, post-processing, and local persistence to extract structured financial data from receipts and small printed documents without sending images or text to external services.

This repository is maintained as a technical showcase. The focus is on engineering decisions, system boundaries, and integration of mobile OCR and ML components in a resource-constrained environment.

## Problem statement

Receipt data is difficult to process reliably on mobile devices. Input quality varies significantly across cameras, lighting conditions, print clarity, and paper condition. Even when OCR succeeds, receipts are rarely formatted consistently enough to map directly into structured fields such as merchant name, total amount, tax, date, and line items.

The project investigates how to build a practical offline pipeline that can:

- capture receipt images on Android devices
- improve image quality for OCR
- extract text using on-device models
- parse noisy OCR output into structured financial fields
- persist results locally for later access and validation

## Engineering approach

The application is designed around an offline-first processing flow. Receipt images are captured locally, normalized for OCR, passed through an on-device text recognition pipeline, and then parsed into structured outputs using deterministic extraction rules and validation logic.

The implementation emphasizes separation of concerns between image handling, OCR execution, parsing, and storage. This makes it easier to evaluate OCR quality independently from parsing behavior, and easier to iterate on preprocessing or extraction logic without rewriting the full pipeline.

Key engineering priorities:

- keep all document processing on-device
- reduce OCR failure rates through preprocessing
- isolate parsing logic from OCR model integration
- store structured outputs locally using SQLite
- make performance tradeoffs explicit for mid-range Android devices

## Architecture overview

The system can be described as a staged pipeline:

1. **Camera Input**  
   Receipt image is captured or imported on the device.
2. **Image Preprocessing**  
   The image is normalized through cropping, grayscale conversion, contrast adjustment, resizing, and orientation correction to improve OCR quality.
3. **OCR Pipeline**  
   PaddleOCR and TensorFlow Lite components are used to detect and recognize text regions on-device.
4. **Text Parsing**  
   OCR output is cleaned, tokenized, and evaluated with rule-based parsing logic to identify candidate fields such as merchant, totals, tax, dates, and items.
5. **Structured Data Output**  
   Parsed results are mapped into a domain model with confidence-aware handling for incomplete or ambiguous fields.
6. **Local Database Storage**  
   Final structured records are stored in SQLite for offline access and later review.

See [architecture.md](/Users/godson/AndroidStudioProjects/rcpt/showcase/docs/architecture.md) for a diagram-ready description of the data flow.

## Key engineering challenges

- **OCR noise**  
  Low contrast images, skewed captures, motion blur, and thermal print artifacts introduce recognition errors that propagate into downstream parsing.
- **Inconsistent receipt formats**  
  Merchants use widely different layouts, abbreviations, and ordering conventions, making field extraction difficult to generalize with fixed rules.
- **Mobile performance tradeoffs**  
  Preprocessing and OCR improve accuracy, but they also increase CPU, memory, and latency costs on-device.
- **Parsing messy text**  
  OCR output often contains broken lines, duplicated tokens, incorrect symbols, and partial numbers, so extraction logic must be defensive rather than optimistic.

## Technology stack

- Kotlin
- Android SDK
- PaddleOCR
- TensorFlow Lite
- SQLite

## Current status

RCPT is an engineering exploration focused on validating an offline OCR and parsing pipeline on Android. The repository is intended to showcase architecture, implementation direction, and technical problem solving rather than represent a finalized production system.

Current work is centered on:

- evaluating OCR quality across real receipt images
- refining preprocessing steps for more stable recognition
- building parsing rules for common receipt fields
- organizing local persistence for structured extraction results

Reference snippets for the OCR-to-structured-data flow are included under [sample-code](/Users/godson/AndroidStudioProjects/rcpt/showcase/sample-code).

## Future improvements

- introduce confidence scoring for extracted fields and surface low-confidence results for review
- benchmark preprocessing and OCR latency across low-end and mid-range devices
- expand parsing support for multi-line items, discounts, and multi-tax receipts
- add test fixtures covering noisy OCR outputs and merchant-specific edge cases
- improve document boundary detection and auto-cropping before OCR
