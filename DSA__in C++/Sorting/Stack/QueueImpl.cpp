
#include <bits/stdc++.h>
using namespace std;

class QueueIMPL {
    int start = -1, end = -1;
    int size = 10, currentsize = 0;
    int q[10];

public:
    void push(int x) {
        if (currentsize == size) {
            cout<<"Queue Overflow" <<endl;
            return;
        }

        if (currentsize == 0) {
            start = 0;
            end = 0;
        }
        else {
            end = (end + 1) % size;
        }

        q[end] = x;
        currentsize++;
    }

    int pop() {
        if (currentsize == 0) {
            cout << "Queue Underflow" << endl;
            return -1;
        }

        int ele = q[start];

        if (currentsize == 1) {
            start = -1;
            end = -1;
        }
        else {
            start = (start + 1) % size;
        }

        currentsize--;
        return ele;
    }

    int Top() {
        if (currentsize == 0) {
            cout << "Queue is Empty" << endl;
            return -1;
        }

        return q[start];
    }

    int Size() {
        return currentsize;
    }
};

int main() {
    QueueIMPL q;

    q.push(10);
    q.push(20);
    q.push(30);

    cout << "Front element: " << q.Top() << endl;
    cout << "Queue size: " << q.Size() << endl;

    cout << "Removed element: " << q.pop() << endl;

    cout << "Front element: " << q.Top() << endl;
    cout << "Queue size: " << q.Size() << endl;

    return 0;
}
