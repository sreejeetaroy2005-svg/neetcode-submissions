class Solution {
    public boolean lemonadeChange(int[] bills) 
    {
        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(5,0);
        map.put(10,0);
        map.put(20,0);
        for(int i=0;i<bills.length;i++)
        {
            int curr=bills[i];
            if(curr==5)
            {int u=map.get(5);
            map.remove(5);
            map.put(5,u+1);
                continue;}
            else if(curr==10)
            {
                if(map.get(5)>=1)
                {
                    int c=map.get(5);
                    map.remove(5);
                    map.put(5,c-1);
                    int b=map.get(10);
                    map.remove(10);
                    map.put(10,b+1);
                }
                else
                return false;
            }
            else
            {
                  //15=10+5 or 5+5+5
                  if((map.get(10)>=1&&map.get(5)>=1))
                  {
                        int t=map.get(20);
                        map.remove(20);
                        map.put(20,t+1);
                        int r=map.get(10);
                        map.remove(10);
                        map.put(10,r-1);
                        int s=map.get(5);
                        map.remove(5);
                        map.put(5,s-1);

                  }
                  else if(map.get(5)>=3)
                  {
                    int t=map.get(20);
                        map.remove(20);
                        map.put(20,t+1);
                    int y=map.get(5);
                    map.remove(5);
                    map.put(5,y-3);

                  }
                  else
                  return false;
            }
        
        }
        return true;
        
    }
}