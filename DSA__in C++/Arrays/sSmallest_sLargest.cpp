#include<bits/stdc++.h>
using namespace std;
int SecondLargest(vector<int> arr,int n);
int SecondSmallest(vector<int> arr,int n);
int main(){
  int n;
  cin>>n;
  vector<int> arr(n);
  for (int i = 0; i <n; i++){
    cin>>arr[i];
  }
  int sLargest = SecondLargest(arr,n);
  int sSmallest = SecondSmallest(arr,n);
  // cout << "Second Largest: " << sLargest << endl;
  // cout << "Second Smallest: " << sSmallest << endl;
  vector<int> result = {sSmallest,sLargest};
  for(int x: result){
    cout<<x<<" ";
  }
  
  return 0;
}
int SecondLargest(vector<int> arr,int n){
  int largest = arr[0];
  int sLargest = INT_MIN;
  for (int i = 1; i <n; i++)
  {
    if(arr[i]>largest){
      sLargest = largest;
      largest = arr[i];
    }
    else if(arr[i]<largest && arr[i]>sLargest )
    {
      sLargest = arr[i];
  }
  
}
if(sLargest == INT_MIN) return -1;
return sLargest;
}
int SecondSmallest(vector<int> arr,int n){
  int smallest = arr[0];
  int sSmallest = INT_MAX;
  for (int i = 1; i <n; i++){
    if(arr[i]<smallest){
      sSmallest = smallest;
      smallest = arr[i];
    }
    else if(arr[i]>smallest&& arr[i]<sSmallest){
      sSmallest  = arr[i];
    }
  } 
  if(sSmallest == INT_MAX) return -1; 
  return sSmallest;  
  }
  

