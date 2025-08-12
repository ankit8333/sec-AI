public int secondLastDigit(int num) {
    num = Math.abs(num); // make it positive

    if (num < 10) { // single-digit case
        return -1;
    }

    return (num / 10) % 10; // second last digit
}