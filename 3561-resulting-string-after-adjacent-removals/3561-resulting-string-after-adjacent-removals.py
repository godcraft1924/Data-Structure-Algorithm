class Solution:
    def resultingString(self, s: str) -> str:
        stack = []
        for i in s :
            if stack:
                ans = abs(ord(stack[-1]) - ord(i))
                if ( ans % 24 ==  1 ):
                    stack.pop()
                else:
                    stack.append((i))
            else: 
                stack.append((i))
        # print(stack)
        return "".join(stack) 