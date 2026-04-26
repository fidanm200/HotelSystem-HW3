public int countDirtyRooms(char[] statuses) {
    int count = 0;
    for (char s : statuses) {
        if (s == 'D') count++; // [cite: 23, 24]
    }
    return count;
}

void main() {
}