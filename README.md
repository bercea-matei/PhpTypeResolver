## Purpose:
- Light-weight static analysis tool that determines the type of a PHP variable based only on its `@var` documentation block using the following API:
- `PhpVariable`:
    - `getDocBlock()`: Returns the `PhpDocBlock` object, or `null`.
    - `getName()`: Returns the variable name (e.g., `"$user"`).
- `PhpDocBlock`:
    - `getTagsByName(String tagName)`: Returns a list of `DocTag` objects for a specific tag.
- `DocTag`:
    - `getValue()`: Returns the full text content (e.g., `"User $admin"`).
- `TypeFactory`:
    - `createType(String typeName)`: Converts a string to a `PhpType`.
    - `createUnionType(List<PhpType> types)`: Combines multiple `PhpType` objects into a `UnionType`.
note: 
- the standalone program is the `TypeResolver` class which returns the type of a variable via `inferTypeFromDoc` function.
- the API's are outside of this project's scope, as such they are more or less simple versions of what they should have been or downright hard-coded.
## Prerequisites:
- Java 17 or higher
- Maven 3.6+
## How to build:
```
mvn clean install
```
## How to test:
```
mvn test
```
## Behavior:
- if we find between the `DocTag` objects any match for our variable name we return the type/union of types for those match(es)
- if there is no match by name we assume the anonymous specifications to be representing our variable and return their type/union of types
- as a fallback we always return "mixed" type
- non-matching variable names get filtered out
- we check for different formatting done by the user such as: string|string (duplication) and |string||int ( '|' abuse)

## Example Usage:
```java
TypeResolver resolver = new TypeResolver();

// Simulate: /** @var string $id | @var int $id */
PhpDocBlock doc = new PhpDocBlock(List.of(
    new DocTag("var", "string $id"),
    new DocTag("var", "int $id")
));

PhpVariable var = new PhpVariable(doc, "$id");
PhpType inferred = resolver.inferTypeFromDoc(var);

System.out.println(inferred.getTypeName()); // Output: "string|int"
```
note: 
- example is provided inside the App.java file and can be ran after
- to run it:
	```
	mvn package
	java -jar target/PhpTypeResolver-1.0-SNAPSHOT.jar
	```

## Trade-offs and limitations:
1. Allocation Pressure
	- for simplicity of the exercise we chose to write simple clean java code instead of completely fast code
	- **Problem:** Inspecting lots of `PhpVariables` in a short amount of time will create multiple java Objects that will, then have to be handled by the `GC` (garbage collector).
	- **Solution:** we could use the `Flyweight Pattern`, our `PhpType` objects could be created only once and just referenced.
2. Context Blindness
	- we don't handle Namespaces or Aliases
3. Generics Failure
	- **Problem:** 
		- array<string, User> $users
		- as of now we don't have a way to treat generics, so they default to "mixed"


