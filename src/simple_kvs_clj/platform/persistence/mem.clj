(ns simple-kvs-clj.platform.persistence.mem
  (:require
   [simple-kvs-clj.storage.contracts :as contracts]))

(def index (atom {}))

(defrecord MemClient []
  contracts/Client
  (obtain [this key]
    (get @index key))
  (_set [this key value]
    (swap! index assoc key value))
  (delete [this key]
    (swap! index dissoc key)))
