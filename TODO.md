# Titan IDE - Implementation Checklist

## Phase 1: AI Settings + Provider-Agnostic AI Client Foundation
- [ ] Inspect existing DB/entities and DI to integrate AI provider persistence.
- [ ] Add DataStore-based settings repository + encrypted secret storage (API keys) using Android Keystore.
- [ ] Define domain models for AI providers (all fields from spec) + import/export (JSON).
- [ ] Add AI provider use-cases: add/edit/delete/duplicate, switch active provider, test connection.
- [ ] Add Retrofit/OkHttp AI client factory driven purely by provider config (no hardcoded providers).
- [ ] Implement minimal chat request endpoint(s) to validate dynamic provider selection.
- [ ] Replace `SettingsScreen.kt` with real AI Settings UI (CRUD providers + test connection).
- [ ] Replace `AIScreen.kt` stub with dynamic provider-backed request flow (non-streaming first if needed).
- [ ] Wire DI: Hilt modules for DataStore, encryption, repositories, and AI client.
- [ ] Update `build.gradle.kts` dependencies if required.

## Verification
- [ ] Run `./gradlew :app:assembleDebug`.
- [ ] Add/execute unit tests for provider mapping + import/export.
- [ ] Manual device test: create provider → save → test connection → send prompt.

