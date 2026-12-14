class Solution {
    public int[] asteroidCollision(int[] asteroids) {
    Stack<Integer> st = new Stack<>();
    int n=asteroids.length;
    for(int i=0;i<n;i++)
    {
        boolean flag=true;        
        while(asteroids[i]<0 && !st.isEmpty() && st.peek()>0)
        {
            if(Math.abs(asteroids[i])>st.peek())
            {
                st.pop();
            }
            else if(Math.abs(asteroids[i])==st.peek())
            {
                st.pop();
                flag=false;
                break;
            }
            else
            {
                flag=false;
                break;
            }
        }
        if(flag==true)
        {
            st.push(asteroids[i]);
        }
    }   
    int[] ans=new int[st.size()];
    for(int i=st.size()-1;i>=0;i--)
    {
        ans[i]=st.peek();
        st.pop();
    }
    return ans;
    }
}