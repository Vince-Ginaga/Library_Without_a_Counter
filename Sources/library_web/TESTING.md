# Automated Tests

The Maven project uses `smartshelf` as its Java source directory. The JUnit 5 test classes are under `src/test/java/edu/library/features`.

## Test classes
- `StudentTest`: tests `Student extends User`, including inherited user operations and student-specific behavior.
- `AdministratorTest`: tests the librarian/administrator operations. `Administrator` is a separate class, not a subclass of `User`.
- `BookFeatureTest`: tests the catalogue helper class `edu.library.features.Book`. The test uses the domain model `edu.library.model.Book` explicitly to avoid the same-package name collision.

## Run
Open a terminal in this folder (`Sources/library_web`) and run:

```bash
mvn test
```
