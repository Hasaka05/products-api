The DigitalProductTest class checks discount calculations, valid and invalid discount rates, and preservation of the original price; ProductServiceTest checks product retrieval, saving, deletion and exception handling; and InMemoryProductRepositoryTest checks ID assignment, missing-product lookup and deletion using the real repository.



In ProductServiceTest, the repository is mocked so the tests check ProductService behaviour and repository interactions without executing the real repository implementation, meaning a failure identifies a problem in the service logic or its interaction with the repository rather than proving that the repository's actual code is faulty.



The initial coverage report showed 56% line coverage for ProductService (9/16 lines) and 27% for InMemoryProductRepository (3/11 lines), with findByName(), getAllSummaries() and findAll() still not covered in that report; additionally, the shouldKeepOriginalPriceWhenDiscountIsRejected test found a real bug because discountedPrice initially remained 0.0 instead of the original 9.99, which was fixed by initializing it in the constructor.

