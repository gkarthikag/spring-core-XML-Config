package org.example.library;

public class Member {

        private String memberId;
        private String name;

        public Member() {
            // no-arg constructor required for setter injection
        }

        // Setter injection
        public void setMemberId(String memberId) {
            this.memberId = memberId;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getMemberId() { return memberId; }
        public String getName() { return name; }

        @Override
        public String toString() {
            return "Member [memberId=" + memberId + ", name=" + name + "]";
        }
    }


