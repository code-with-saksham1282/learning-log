#include<bits/stdc++.h>
using namespace std;
int main(){
    map<char, int> mpp;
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