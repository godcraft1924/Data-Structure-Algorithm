class Cashier:

    def __init__(self, n: int, discount: int, products: list[int], prices: list[int]):
        self.price = {}
        self.products = products
        self.n = n 
        self.discount = discount 
        self.CountCustomer = 0   
        for i in range(len(products)): 
            self.price[products[i]] = prices[i]    
        print(self.price)

    def getBill(self, product: list[int], amount: list[int]) -> float:
        total  = 0 
        self.CountCustomer += 1 
        for i in range(len(product)): 
            # print(product[i]," ",self.price[product[i]] ," ", amount[i])
            total += self.price[product[i]] * amount[i] 
        if self.CountCustomer %   self.n  == 0 :
            total = total*((100-self.discount)/100)
        return total
        


# Your Cashier object will be instantiated and called as such:
# obj = Cashier(n, discount, products, prices)
# param_1 = obj.getBill(product,amount)