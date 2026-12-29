---
name: mvvm-implementation
description: Implement ViewModels, UiState, events and effects. Use when: Adding screen logic.
---

# mvvm-implementation

## Description
Implement ViewModels, UiState, events and effects.

## When to use
Adding screen logic.

## Required inputs
UiState/Event contract, use cases.

## Procedure
1. Write UiState sealed/data class.
2. ViewModel with MutableStateFlow + public StateFlow.
3. Handle events in onEvent; call use cases in viewModelScope.
4. One-off effects via Channel.
5. Test with Turbine.

## Technical standards
Single immutable state; no Context; SavedStateHandle for restoration.

## Examples
See reference.

Larger reference material: `references/viewmodel-template.md`.

## Common mistakes
Exposing MutableStateFlow; launching in init without error handling.

## Validation checklist
- [ ] Turbine tests for each state transition

## Expected outputs
ViewModel + tests.
