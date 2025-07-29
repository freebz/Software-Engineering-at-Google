if hasattr(my_object, 'foo'):
    some_var = getattr(my_object, 'foo')



# some_file.py
A_CONSTANT = [
    'foo',
    'bar',
    'baz',
]



# other_file.py
values = []
for field in some_file.A_CONSTANT:
    values.append(getattr(my_object, field))