```kotlin
@Test fun submit_wrongPassword_showsError() = runTest {
  vm.uiState.test { vm.onEvent(Submit("a@b.c","x")); assertTrue(expectMostRecentItem().error != null) }
}
```
