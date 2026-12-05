#include<bits/stdc++.h>
using namespace std;
int main(){
    int n;
    cin>>n;
    int arr [n];
    map<int , int> mpp;
    for(int i=0;i<n;i++){
        cin>>arr[i];
        mpp[arr[i]]++;
    }
    // iterate in the map

    int q;
    cin>>q;
    while(q>0){
        int num;
        cin>>num;
        cout<<mpp[num]<<endl;
    }
        q--;
}