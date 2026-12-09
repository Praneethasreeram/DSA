class Solution {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int l=0;
        int boat=0;
        int r=people.length-1;
        while(l<=r)
        {
          int combinedSum=people[l]+people[r];
          if(combinedSum<=limit)
          {
            
            l++;
          }
          boat++;
          r--;
        }
       return boat; 
    }
}