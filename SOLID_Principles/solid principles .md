 


problems without solid principles:

    Maintainability
    Readability
    Bugs

SOLID:
S - Single Responsibility Principle SRP
O - Open/Close principle
L - Liskov Substitution principle 
I - Interface Segregation Principle
D - Dependency Inversion Principle 


SOLID principles: Quick revision table
Principle	            Main concept	            Key technique
S	                    One responsibility	        Separate classes
O	                    Extend without modifying	Polymorphism
L	                    Child replaces parent	    Correct inheritance
I	                    Small interfaces	        Interface segregation
D	                    Depend on abstractions	    Dependency injection

Real-world application in Spring Boot
Principle	Spring Boot example
SRP	Separate Controller, Service and Repository
OCP	Add new payment implementations
LSP	Different implementations of an interface behave correctly
ISP	Small service interfaces
DIP	Constructor injection using interfaces