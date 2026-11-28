class LibraryException extends Exception{
    LibraryException(String msg){
        super(msg);
    }
}

class MemberNotFoundException extends LibraryException{
    MemberNotFoundException(String msg){
        super(msg);
    }
}

class ItemNotFoundException extends LibraryException{
    ItemNotFoundException(String msg){
        super(msg);
    }
}

class ItemNotAvailableException extends LibraryException{
    ItemNotAvailableException(String msg){
        super(msg);
    }
}

class BorrowLimitExceededException extends LibraryException{
    BorrowLimitExceededException(String msg){
        super(msg);
    }
}

class ItemNotOnLoanException extends LibraryException{
    ItemNotOnLoanException(String msg){
        super(msg);
    }
}

class InvalidInputException extends LibraryException{
    InvalidInputException(String msg){
        super(msg);
    }
}

class ReservationNotAllowedException extends  LibraryException{
    ReservationNotAllowedException(String msg){
        super(msg);
    }
}
