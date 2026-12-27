# SqlSearchAndInsert

[简体中文](README.md)

A collection of Java SQL-processing snippets about matching, merging, and updating in-memory records in a relational database.

## Example: inspect generated SQL without database writes

function1.java contains invented List<HashMap> data and illustrates expressing several records in a MERGE statement and printing the outcome; it is not a database client. Open the file and follow sample data → source SQL fragments → MERGE construction → System.out.println. Do not submit the printed SQL to a production database.

function3.java illustrates a different approach with an existing JDBC Connection: update a matching row or insert if no match exists. It is a fragment awaiting integration, without a standalone main class, complete concurrency guarantees, or database schema. Confirm dialect, constraints, transactions and parameterized writes in your own test database first. There is no dependable one-click run script here; no database was tested.

## Contents

- [function1.java](function1.java): demonstration class that constructs a MERGE statement from sample list data.
- [function3.java](function3.java): historical JDBC PreparedStatement fragment that illustrates update-then-insert when no row matches.
- [function2.java](function2.java): a separate historical automation experiment, not the same as the SQL examples; execution is not recommended and is not documented here.

## Scope

These are unintegrated fragments, not an executable database tool. There is no Maven/Gradle project, database driver configuration, table schema, or test entry point; some Java public classes do not match their filenames.

Use parameterized statements, isolated test databases, and explicitly authorized records for legitimate database development. Do not copy string-built SQL, example identifier-generation logic, or historical transaction handling into production. Review SQL injection, concurrent transactions, error handling, and consistency against the actual database dialect first.

This documentation is based on static source inspection. No database was accessed or code executed.

## License

No standalone license file is present.
