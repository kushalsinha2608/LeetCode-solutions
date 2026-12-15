class Solution {
    public int maximalRectangle(char[][] matrix) {
    int n=matrix.length;
    int m=matrix[0].length;int maxarea=0;
    int[][] psum=new int[n][m];
    for(int j=0;j<m;j++)
    {
        int sum=0;
        for(int i=0;i<n;i++)
        {
            if(matrix[i][j]=='1')
            {
                sum++;
            }
            else
            {
                sum=0;
            }
            psum[i][j]=sum;
        }
    }    
    for(int i=0;i<n;i++)
        {
            maxarea=Math.max(maxarea,largestRectangleArea(psum[i]));
        }
    return maxarea;
    }
    public int largestRectangleArea(int[] arr) {
    Stack<Integer> st = new Stack<>();
    int area=0;int element;int nse,pse;
    int i,n=arr.length;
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