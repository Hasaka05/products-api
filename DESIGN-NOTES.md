\# Design Notes



Modularity: I applied the Dependency Inversion Principle by making ProductService depend on the ProductRepository interface instead of a concrete implementation, as shown in ProductService.java and ProductRepository.java.



Testability: I can now inject a mock or fake ProductRepository into ProductService during testing to test service behaviour without relying on the actual storage implementation, which was not possible with the internally managed product list in Lecture 6.



The swap test: If the application moves to a database, I would replace InMemoryProductRepository with a JDBC-based ProductRepository implementation, while ProductService.java and ProductController.java would remain unchanged.



Failure message



Wanted but not invoked: repository.save(...)



What I learned



assertEquals() checks the returned value, whereas verify() confirms that the repository save method was actually called.







Activity 5 – Discount Tests



The test `shouldKeepOriginalPriceWhenDiscountIsRejected` found a real problem.



Expected value: 9.99  

Actual value: 0.0



The problem was that `discountedPrice` was not initialized with the original product price.



\*\*Fix:\*\* Initialized `discountedPrice` with the original price in the constructor.



The negative discount rate (-0.01) and excessive discount rate (0.21) tests passed.


Activity 6 – ProductService Line Coverage

ProductService Line Coverage: 56% (9/16 lines)

Module target: Above 70%

Result: Target not achieved.

13 tests passed during the coverage run.



Activity 7 – Test Quality Review

I reviewed all the tests written today using the question: "What code change would make this test fail?"

- DigitalProductTest checks discount calculations, accepted boundaries, rejected rates, and preservation of the original price.
- ProductServiceTest checks returned products, exceptions, saving, and deleting behavior using Mockito verification.
- InMemoryProductRepositoryTest checks ID assignment, missing product lookup, and deletion using real repository code.

The tests use assertions and Mockito verification to check expected behavior. Coverage shows which lines were executed, while assertions verify whether the behavior is correct.
