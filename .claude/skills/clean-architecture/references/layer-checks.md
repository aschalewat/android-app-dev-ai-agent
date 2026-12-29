# Layer checks
```
grep -R --include=*.kt -E '^import (android|androidx|retrofit2|androidx.room)' domain/src/main && echo VIOLATION
```
