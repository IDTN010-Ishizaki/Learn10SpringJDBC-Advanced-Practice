curl -X POST "http://localhost:8080/movies/1/reviews?rating=5&comment=string&reviewer=string&trace=true" -H "Content-Type: applicaton/json" -d "{ \"rating\": 5, \"comment\": \"string\", \"reviewer\": \"string\"}"

curl -X POST "http://localhost:8080/movies/1/reviews?rating=5&comment=string&reviewer=string&trace=true"