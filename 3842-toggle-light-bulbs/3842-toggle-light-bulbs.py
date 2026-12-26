class Solution:
    def toggleLightBulbs(self, bulbs: list[int]) -> list[int]:
        setty  =[False]*101
        for i in range( len(bulbs)) :
            if  setty[bulbs[i]]   :
                setty[bulbs[i]] = False
            else :
                setty[bulbs[i]] = True
        result = []
        for i in range (len(setty)) :
            if setty[i] :
                result.append(i)
        return result