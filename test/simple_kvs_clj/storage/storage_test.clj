(ns simple-kvs-clj.storage.storage-test
  (:require [clojure.test :refer :all]
            [simple-kvs-clj.storage.manager :as manager]
            [simple-kvs-clj.platform.persistence.mem :as mem]))

((deftest manager-add-test
   (testing "Should add an item to the storage")
   (let [mem_cli (mem/->MemClient)]
     (manager/add mem_cli "test-key" "test-value")
     (let [item (manager/obtain mem_cli "test-key")]
       (is (= "test-value" (:value item)))
       (is (= "1.0" (:version (:meta item))))))))

(deftest manager-obtain-test
  (testing "Should retrieve an item from the storage by key")
  (let [mem_cli (mem/->MemClient)]
    (manager/add mem_cli "test-key" "test-value")
    (let [item (manager/obtain mem_cli "test-key")]
      (is (= "test-value" (:value item)))
      (is (= "1.0" (:version (:meta item)))))))
