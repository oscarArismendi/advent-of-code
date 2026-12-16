## Thought process part 1
option 1: multiple list
            // 3
            // [o,v][?][?]
            // 4
            // [o,?][?,?][?][v]

option 2: one list with different strings
            // 3
            // [ "o", "", ""] //v != o

            //4
            //[ "o", "", "", 'v']  //y != v

            //5
            // ['o', '' ,'y','v',''] = 5

option 3: we use the pointer 
            // 3
            // if( line[0] === line[3] //until length of string
            // 4 % 3 =1 
            // 0 3 6  // index % distinctChar = 0
            // 1 4  7 // 4 % 3 =1
            // 2 5  8 // 5 % 3 = 2
            //o??v???y
            // for begin distic... size

## Thought process part 2

We probably just need to have it everything in one line and the part1 will still work
