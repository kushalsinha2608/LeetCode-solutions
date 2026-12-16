class StockSpanner {
int price[];
int span[];
int top;
    public StockSpanner() {
    price=new int[10000];
    span=new int[10000];
    top=-1;    
    }
    
    public int next(int p) {
    int s=1;
    while(top>=0 && price[top]<=p)
    {
        s+=span[top];
        top--;
    }    
    top++;
    price[top]=p;
    span[top]=s;
    return s;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */