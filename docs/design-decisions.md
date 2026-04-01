# Design Decisions

## Repository intent

This repository is structured as a technical showcase for a mobile AI project. The goal is to highlight architecture, implementation approach, and engineering tradeoffs rather than package the work as a production-ready application.

## Key decisions

### Offline-first processing

Receipt images and extracted data remain on-device. This avoids network dependency, reduces privacy concerns for financial documents, and makes the project a stronger demonstration of edge inference constraints.

### Pipeline separation

The system is modeled as separate stages for preprocessing, OCR, parsing, and storage. This keeps model integration concerns separate from extraction logic and makes it easier to test each stage independently.

### Rule-based structured extraction

Receipt parsing is handled through deterministic rules and heuristics rather than a heavier end-to-end extraction model. For this problem, that tradeoff improves debuggability and makes OCR failure modes easier to inspect.

### Local persistence with SQLite

SQLite is used to store extracted receipt records locally. It is a practical fit for an offline Android application and keeps the persistence model simple for a showcase project.

### Performance-conscious mobile inference

On-device OCR introduces latency and memory pressure, especially when preprocessing large images. The design prioritizes practical processing steps that improve accuracy without turning the capture flow into a long-running background job.

## Known constraints

- OCR quality depends heavily on image quality and receipt print condition.
- Merchant-specific layout variation limits fully generic parsing accuracy.
- Rule-based extraction can degrade when OCR output is incomplete or heavily corrupted.
- Mobile inference quality and latency vary significantly across devices.

## Next documentation additions

- add sample OCR inputs and parsed outputs under `sample-code/`
- add annotated screenshots under `screenshots/`
- document parsing heuristics with concrete examples from noisy receipts

