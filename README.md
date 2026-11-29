# Lab4

Maven project used for the DevOps lab.

Run the local tests with:

```powershell
mvn -B test
```

## Jenkins automation

The `dev` branch is checked by Jenkins every three minutes. After the Maven
tests pass, Jenkins automatically creates a pull request to `main`.
