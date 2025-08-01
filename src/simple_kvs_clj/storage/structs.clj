(ns simple-kvs-clj.storage.structs)

(defrecord Metadata [^String version])

(defrecord Item [^String key value ^Metadata meta])
