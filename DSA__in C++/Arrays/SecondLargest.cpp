#include<bits/stdc++.h>
using namespace std;
int main(){
int n;
cin>>n;
int arr[n];
for(int i = 0;i<n;i++){
  cin>>arr[i];
}
int max = arr[0];
int secondmax = INT_MIN;
for (int i = 1; i <n; i++)
{
  if(arr[i]>max) max = arr[i];
}
for(int i = 0;i<n;i++){
  if(arr[i]>secondmax && arr[i]!=max){
    secondmax = arr[i];
  }
}
if(secondmax== INT_MIN) return -1; // we have return -1 because if all the elements are equal then their is no secondmax
// and as their is no secondmax so it's value doesn't change and it returns the value of INT_MIN.
cout<<secondmax<<endl;
}
