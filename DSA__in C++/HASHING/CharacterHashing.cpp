#include<bits/stdc++.h>
using namespace std;

int main(){
 string S;
 cin>>S;
//  int hash[26] = {0}; // for lowercase or uppercase letters separately
    // precompute
 int hash[256] ={0};  // for all characters 
 for (int i = 0; i <S.size(); i++)
 {
//    hash[S[i]-'A']++;
//   hash[S[i]-'a']++;
   hash[S[i]]++;
 }
 int q;
 cin>>q;
 while(q>0){
    char ch;
    cin>>ch;
    // fetch
    cout<<hash[ch]<<endl;
   //  cout<<hash[ch-'a']<<endl;
   // cout<<hash[ch-'A']<<endl;
 }
 
 
}