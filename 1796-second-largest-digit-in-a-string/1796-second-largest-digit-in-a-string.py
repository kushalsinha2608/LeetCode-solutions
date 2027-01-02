class Solution(object):
    def secondHighest(self, s):
        """
        :type s: str
        :rtype: int
        """
        lst=[]
        for ch in s:
            if ch.isdigit():
                lst.append(int(ch))
        lst=list(set(lst))
        lst.sort()
        if len(lst)<2:
            return -1
        ans=lst[-2]
        return ans

        
        