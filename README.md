# reproducer-a

Run the GreetingResource.java test.
It should pass, proving that the default response status code for void POST methods is 204.
However, if you look under /target/openapi.yaml, you'll see that the generated OpenAPI documents the response code as 201.

The two defaults contradict each other.
In my opinion, OpenAPI is wrong, because a POST does not necessarily prove that anything is created.