# Project Lumos
Netflix-style Android TV client powered by Plex (unofficial).

## Overview
Project Lumos is a TV-first browsing experience inspired by Netflix-style rows, designed for Android TV.
It uses a shared Kotlin Multiplatform core to support future iOS and web clients.

## Goals
- Android TV-first UX (D-pad focus, smooth rows)
- Plex-powered library browsing (metadata + artwork)
- Shared core logic via Kotlin Multiplatform
- MVP playback via handoff (future: native playback)

## Architecture (planned)
- Android TV UI: Jetpack Compose (TV-optimized)
- Shared core: Kotlin Multiplatform (Plex API, models, caching)
- Playback: Plex handoff for MVP

## Status
✅ Step 1: Android TV emulator running + app launching

## Roadmap
See `docs/roadmap.md`.

