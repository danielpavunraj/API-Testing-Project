Feature: Testing PUT request
Scenario:  Testing the API
Given  the user is in the URL https://jsonplaceholder.typicode.com/posts/1
When  he sends a PUT request
Then he recieves a status code of 200
