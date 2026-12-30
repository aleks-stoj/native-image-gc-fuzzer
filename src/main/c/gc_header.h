// https://github.com/oracle/graal/blob/master/substratevm/src/com.oracle.svm.tutorial/native/mydata.h

#include <stdint.h>

typedef struct {
    int32_t event_id;
} gc_native_event;

typedef struct {
    gc_native_event base;
    int32_t object_id;
} allocate_object_event;

typedef struct {
    gc_native_event base;
    int32_t object_id;
    int32_t element_type;
    int32_t array_length;
} allocate_array_event;

typedef struct {
    gc_native_event base;
    int32_t generation;
} collect_event;

typedef struct {
    gc_native_event base;
    int32_t object_id;
} add_gc_root_event;

typedef struct {
    gc_native_event base;
    int32_t object_id;
} remove_gc_root_event;

typedef struct {
    gc_native_event base;
    int32_t source_id;
    int32_t field_index;
    int32_t target_id;
} write_field_reference;

typedef struct {
    gc_native_event base;
    int32_t array_id;
    int32_t array_index;
    int32_t target_id;
} write_array_reference;