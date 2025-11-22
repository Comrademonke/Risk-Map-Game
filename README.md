# Risk Map Game

A simulation of a real case scenario where a company offering international delivery wants to implement software to find the optimal routing across the world. 
The map uses a graph data structure and breadth first search (BFS) to model routes and optimize costs.

<img width="1251" height="701" alt="image" src="https://github.com/user-attachments/assets/8cf6d886-2730-4953-b52e-5fb6d678ff96" />

This map is a simplified version of the world, featuring 42 countries grouped into 6 continents: Europe, North America, South America, Africa, Asia, and Australia. 
The gray lines indicate connections between countries that can be reached via land or water.

By traversing this graph, we can simulate routing across countries. For example, to get from Congo to Brazil, a valid path is Congo → North Africa → Brazil. 
You can’t jump directly between non-adjacent countries like Congo and Brazil without passing through their shared neighbors.

When the user types an incorrect country name (i.e., a country not present in the file), a custom exception is thrown. 
The custom exception is caught and recovers from the issue by asking the user to insert another country name.


The game is run in the terminal using the following commands:

<img width="520" height="79" alt="image" src="https://github.com/user-attachments/assets/f8124190-9745-495b-b7f4-0f346b4e1147" />


# Command to run:
To run the system use the following command:

For Unix/Mac OS:
- './mvnw compile exec:java@run' 

For Windows:
- '.\mvnw.cmd compile exec:java@run' 
