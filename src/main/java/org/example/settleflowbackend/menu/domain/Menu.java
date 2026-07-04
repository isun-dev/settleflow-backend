package org.example.settleflowbackend.menu.domain;

import jakarta.persistence.*;
import org.example.settleflowbackend.common.domain.BaseTimeEntity;
import org.example.settleflowbackend.store.domain.Store;

// 중요한건 Store와의 관계이다.
// Menu는 단독존재하지 않고 Store에 속해 있다.
@Entity
@Table(name = "menus")
public class Menu extends BaseTimeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", length = 100, nullable = false)
    private String name;

    // 가격, 주문금액, 결제금액, 정산 금액을 나중에 연결해야 하니까 Long으로 통일필요
    // length는 보통 String 같은 문자 컬럼 길이를 지정할때 의미가 있다
    @Column(name = "price", nullable = false)
    private Long price; // double, float 같은 경우는 부동소수점 오차 가능

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private MenuStatus status;

    // Menu 조회 시 항상 Store 정보가 필요한것은 아니어서 LAZY로 설정.
    // menus 테이블에 store_id 컬럼을 만들고, 이 menu가 어떠 store에 속하는지 연결하겠다는 의미.
    /**
     * Menu 객체의 store 필드
     * ↔
     * menus 테이블의 store_id 컬럼
     * ↔
     * stores 테이블의 id 컬럼
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "store_id", nullable = false) // 이 객체 관계를 DB 테이블의 어떤 컬럼으로 연결할것인지 지정하는 JPA어노테이션
    private Store store;

    // Menu 객체가 생성될떄 항상 유효한 기본 상태로 만들어지게 하기 위해서다.
    // 예를 들어 모두 NULL로 들어갈수 있기 때문에, 생성자로 강제해두는 것이다.
    private Menu(String name, Long price, Store store) {
        this.name = name;
        this.price = price;
        this.store = store;
        this.status = MenuStatus.ACTIVE;

    }

    protected Menu() {
    }

    // 메뉴를 만들때 검증이 필요한 것들 검증하고 엔티티를 만들어서 응답한다.
    public static Menu create(String name, Long price, Store store) {
        validateStore(store);
        validateName(name);
        validatePrice(price);
        return new Menu(name, price, store);
    }

    private static void validateStore(Store store) {
        if (store == null) {
            throw new IllegalArgumentException("매장은 NULL이 될수 없습니다");
        }
    }

    private static void validateName(String name) {
        if (name == null || name.isBlank()) { // 문자열이 비어 있거나 빈공백으로만 이루어져 있으면 true를 리턴한다.
            throw new IllegalArgumentException("메뉴명은 null이거나 비어있을수 없습니다");
        }
    }

    private static void validatePrice(Long price) {
        if (price == null || price <= 0) {
            throw new IllegalArgumentException("메뉴 가격은 0보다 커야 합니다");
        }
    }
}
