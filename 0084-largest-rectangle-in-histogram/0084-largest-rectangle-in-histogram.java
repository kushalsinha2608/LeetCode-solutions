class Solution {
    public int largestRectangleArea(int[] arr) {
    Stack<Integer> st = new Stack<>();
    int area=0;int element;int nse,pse;
    int i,n=arr.length;
    if(n==1)
    {
        return arr[0];
    }
    for(i=0;i<n;i++)
    {
        while(!st.isEmpty() && arr[st.peek()]>arr[i])
        {
            element=st.peek();
        st.pop();
        nse=i;
        if(st.isEmpty())
        {
            pse=-1;
        }
        else
        {
            pse=st.peek();
        }
        area=Math.max(area,(nse-pse-1)*arr[element]);
        }
        st.push(i);
    }    
    while(!st.isEmpty())
    {
        nse=n;
        element=st.peek();
        st.pop();
        if(st.isEmpty())
        {
            pse=-1;
        }
        else
        {
            pse=st.peek();
        }
        area=Math.max(area,(nse-pse-1)*arr[element]);
    }
    return area;
    }
}