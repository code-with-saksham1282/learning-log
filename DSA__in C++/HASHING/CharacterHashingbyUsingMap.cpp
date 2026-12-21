#include<bits/stdc++.h>
using namespace std;
int main(){
    // - Use unordered_map when you need faster searching and don't need sorted keys.
    // - Use map when you need keys in sorted order or ordered operations like lower_bound().
    unordered_map<char, int> mpp;
    // map<char, int> mpp;
    string s;
    cin>>s;
    for (int i = 0; i <s.size(); i++)
    {
        mpp[s[i]]++;
    }
    // iterate in the map
    for(auto it : mpp){
        cout<<it.first<<" -> "<<it.second<<", ";
    }
    int q;
    cin>>q;
    while(q>0){
        char ch;
        cin>>ch;
        cout<<mpp[ch]<<endl;
        q--;
    }
    
}