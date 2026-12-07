/*

Copyright 2026 Liquid Markets Limited, 
github.com/dannyb2018

Licensed under the Apache License, Version 2.0 (the "License");
you may not use this file except in compliance with the License.
You may obtain a copy of the License at

    http://www.apache.org/licenses/LICENSE-2.0

Unless required by applicable law or agreed to in writing, software
distributed under the License is distributed on an "AS IS" BASIS,
WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
See the License for the specific language governing permissions and
limitations under the License.

*/

import jakarta.jws.WebMethod;
import jakarta.jws.WebService;

// A @WebService.targetNamespace must be specified on classes with no package
@WebService(targetNamespace = "http://liquidmarkets.ai/BookService")
public class QPBookService 
{
    private QPBook onlyBook;

    public QPBookService() 
    {
        onlyBook = new QPBook();
        onlyBook.setAuthor("Dan Diephouse");
        onlyBook.setTitle("Using Axis2");
        onlyBook.setIsbn("0123456789");
    }

    @WebMethod
    public QPBook[] getBooks() 
    {
        return new QPBook[]{onlyBook};
    }

    @WebMethod
    public QPBook findBook(String isbn) 
    {
        QPBook foundBook = null;

        if (onlyBook.getIsbn().equals(isbn))
        {
            foundBook = onlyBook;
        }

        return foundBook;
    }     
}
