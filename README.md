Recipes APIS 

Structure: 

This service was devieded into main four sections:

1-Controller

2-Model

3-Service

4-Usecase 

5-Configuartion 

6-Communication

Each request hit is received by the controller to the specific endpoint then it will be validated then moved to service section 
which call the specific usecase and handle the business 

The communication part since its use Rest then i put the call in same method which is can be used by all the usecases

and the configuration part to prepare beans to be used when the service is up


Setup Instructions: 

1-Go to application.properties, and set you spoonacular API KEY 
2- decide how many rows you want to service to retrieve each hit 
3-Run the service 
4-run the front end project and access the site http://localhost:5173/


AI usage: 

During this project , AI was my tool to build and enhance the project , mostly has been used for the front end building
and enhancing the UI , also used in the back end for some code decisions and which is better to go with , plus also was helpfully in Unit testing

Most challenges with AI was when i tried to enhance my UI, and wanted to give more enhanced look , it took some time and different 
approaches to get what i want from it 

Most code that was generated from the UI was understandable and easy to update on , which was more helpfully 




