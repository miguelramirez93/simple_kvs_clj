(ns simple-kvs-clj.storage.manager
  (:require [simple-kvs-clj.storage.contracts :as contracts]
            [simple-kvs-clj.storage.structs :as structs]))

(defn add
  "Add a new item to the storage."
  [client ^String key value]
  (let [item (structs/map->Item
              {:key key
               :value value
               :meta (structs/map->Metadata {:version "1.0"})})]
    (contracts/_set client key item)))

(defn obtain
  "Retrieve an item from the storage by key."
  [client ^String key]
  (contracts/obtain client key))
