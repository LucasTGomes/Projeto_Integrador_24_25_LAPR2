
# US003 - Add a City

## 4. Tests

This section describes how the tests were designed to ensure the correct fulfillment of the requirements.

### Test 1: Constructor with Auto Blocks
```java
@Test
void testConstructorWithAutoBlocks() {
    String name = "Springfield";
    int x = 10;
    int y = 20;
    int expectedNumHouseBlock = 50;

    City city = new City(name, x, y);

    assertEquals(name, city.getName());
    assertEquals(x, city.getX());
    assertEquals(y, city.getY());
    assertEquals(expectedNumHouseBlock, city.getNumHouseBlock());
}
```

### Test 2: Constructor with Manual Blocks
```java
@Test
void testConstructorWithManualBlocks() {
    String name = "Shelbyville";
    int x = 15;
    int y = 25;
    int numHouseBlock = 100;

    City city = new City(name, x, y, numHouseBlock);

    assertEquals(name, city.getName());
    assertEquals(x, city.getX());
    assertEquals(y, city.getY());
    assertEquals(numHouseBlock, city.getNumHouseBlock());
}
```

### Test 3: Null Name Handling
```java
@Test
void testConstructorWithNullName() {
    Exception exception = assertThrows(NullPointerException.class, () -> new City(null, 10, 20));
    assertEquals("Name cannot be null", exception.getMessage());
}
```

### Other Tests
- Edge cases for coordinates and house blocks.
- Equality and hashCode validation.

## 5. Construction (Implementation)

The implementation followed the design closely. Evidence of correctness includes:

- The `City` class has constructors for automatic and manual block creation.
- Default behavior validated through `City.createWithAutoBlocks()` and `City.createWithManualBlocks()`.
- Tests located under `src/test/java/pt/ipp/isep/dei/domain/CityTest.java`.

Relevant commits:
- `feat(City): add support for auto and manual block creation`
- `test(City): add unit tests for constructor and helper methods`

## 6. Integration and Demo

This feature integrates into the system via the `AddCityUI` interface, which interacts with `AddCityController` and the repository singleton to access map data and persist cities.

The integration was confirmed through successful interaction between the UI, controller, repository, and domain layers.

## 7. Observations

- Null name input throws a `NullPointerException`, enforcing data integrity.
- Negative block values are accepted — future enhancement could include validation.
- Consider UI improvements for clearer feedback during map selection.
