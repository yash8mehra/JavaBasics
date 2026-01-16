class TryLinkedList1 {
  public static void main(String[] args) {
    list_node mylist = null;
    list_node tmp = null;
    // first node
    mylist = new list_node(1);
    tmp = mylist;
    // second node
    list_node node2 = new list_node(2);
    tmp.link = node2;
    tmp = tmp.link;
    // third node
    list_node node3 = new list_node(3);
    tmp.link = node3;
    // print out my list
    printList(mylist);
  }

  static void printList(list_node list) {
    while (list != null) {
      System.out.println(list.element);
      list = list.link;
    }
  }
}
