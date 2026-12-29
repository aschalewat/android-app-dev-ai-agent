# Dependency injection (Hilt)
- Constructor injection by default; field injection only for Android entry points.
- Modules: `@Module @InstallIn(SingletonComponent::class)` for app-wide, `ViewModelComponent` for VM-scoped; bind interfaces with `@Binds`.
- Qualifiers (`@IoDispatcher`, `@DefaultDispatcher`, `@ApplicationScope`) for dispatchers and scopes.
- No service locators, no static singletons holding state, no `Context` leaks (use `@ApplicationContext`).
- Test with `@HiltAndroidTest` + `@TestInstallIn` replacing modules; plain unit tests construct classes directly.
