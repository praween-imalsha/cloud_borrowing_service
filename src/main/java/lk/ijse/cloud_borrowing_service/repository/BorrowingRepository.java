package lk.ijse.cloud_borrowing_service.repository;


import lk.ijse.cloud_borrowing_service.entity.Borrowing;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BorrowingRepository extends MongoRepository<Borrowing, String> {
    List<Borrowing> findByMemberId(Long memberId);
    List<Borrowing> findByBookId(String bookId);
    List<Borrowing> findByStatus(String status);
    List<Borrowing> findByMemberIdAndStatus(Long memberId, String status);
}
