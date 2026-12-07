class Solution {
    public int minimumBuckets(String h) {
        char []s=h.toCharArray();
        int n=h.length();
        int count=0;
        for(int i=0;i<h.length();i++){
            if(s[i]!='H'){
                continue;
            }
            if(i>0 && s[i-1]=='B')continue;//left side la bucket iruku apo skip
            if(i+1<n && s[i+1]=='.'){//right side la first place panrom checking it is not the end
                s[i+1]='B';
                count++;
            }else if(i>0 && s[i-1]=='.'){//rigth la ilana left la place panrom
                s[i-1]='B';
                count++;
            }else{
                return -1;
            }
        }
        return count;
    }
}
//h has already food in left->skip
// ipo lyk left la ila then right la empty space iruntha antha bucked vaikalam
//right.->Bucket
//right is blocked(end or H)->left
//both side blocked -> -1