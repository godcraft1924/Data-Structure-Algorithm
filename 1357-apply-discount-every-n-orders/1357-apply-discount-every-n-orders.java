class Cashier {
    int n  ;
    int discount ; 
    int countCusto ; 
    HashMap<Integer , Integer> price = new HashMap<>(); 
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n ; 
        this.discount = discount ; 
        this.countCusto = 0  ; 
        int lo = products.length; 
        for (int i = 0 ; i < lo ; i++){
            price.put(products[i], prices[i]) ;
        }
        
    }
    
    public double getBill(int[] product, int[] amount) {
        double  total = 0.0 ; 
        this.countCusto  += 1  ; 
        int lengthy = product.length; 
        for(int i = 0 ; i < lengthy ; i++){
            total += this.price.get(product[i]) * amount[i];
        } 
        if (this.countCusto % this.n == 0 ){
            total = total * ((100- this.discount)/ 100.00) ; 
        }
        return total  ; 

    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */