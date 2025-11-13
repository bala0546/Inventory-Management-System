import { CommonModule } from '@angular/common';
import { Component, OnInit, ElementRef, ViewChild } from '@angular/core'; // Import ElementRef and ViewChild
import { FormsModule } from '@angular/forms';
import { ApiService } from '../service/api.service';
 
interface Category {
  id: string,
  name:string
}
 
 
@Component({
  selector: 'app-category',
  standalone: true, // Assuming this is a standalone component, otherwise ensure it's in a module
  imports: [CommonModule, FormsModule],
  templateUrl: './category.component.html',
  styleUrl: './category.component.css'
})
 
export class CategoryComponent implements OnInit {
 
  // ViewChild to get a reference to the input element in the template
  @ViewChild('categoryInput') categoryInputRef!: ElementRef;
 
  categories: Category[] = [];
  categoryName:string = '';
  message: string = '';
  isEditing:boolean = false;
  editingCategoryId:string | null = null;
 
  constructor(private apiService: ApiService){}
 
  ngOnInit(): void {
    this.getCategories();
  }
 
  // GET ALL CATEGORIES
  getCategories():void{
    this.apiService.getAllCategory().subscribe({
      next:(res:any) =>{
        if (res.status === 200) {
          this.categories = res.categories;
        }
      },
      error:(error) =>{
        this.showMessage(error?.error?.message || error?.message || "Unable to get all categories" + error)
      }
    })
  }
 
 
  // ADD A NEW CATEGORY
  addCategory():void{
    if (!this.categoryName) {
      this.showMessage("Category name is required");
      return;
    }
    this.apiService.createCategory({name:this.categoryName}).subscribe({
      next:(res:any) =>{
        if (res.status === 200) {
          this.showMessage("Category added successfully")
          this.categoryName = '';
          this.getCategories();
        }
      },
      error:(error) =>{
        this.showMessage(error?.error?.message || error?.message || "Unable to save category" + error)
      }
    })
  }
 
 
 
 
 
  // EDIT CATEGORY
  editCategory():void{
    if (!this.editingCategoryId || !this.categoryName) {
      return;
    }
    this.apiService.updateCategory(this.editingCategoryId, {name:this.categoryName}).subscribe({
      next:(res:any) =>{
        if (res.status === 200) {
          this.showMessage("Category updated successfully")
          this.categoryName = '';
          this.isEditing = false;
          this.editingCategoryId = null; // Clear editing ID after successful update
          this.getCategories();
        }
      },
      error:(error) =>{
        this.showMessage(error?.error?.message || error?.message || "Unable to edit category" + error)
      }
    })
  }
 
  // Set the category to edit AND scroll to the input field
  handleEditCategory(category:Category):void{
    this.isEditing = true;
    this.editingCategoryId = category.id;
    this.categoryName = category.name;
    this.scrollToEditSection(); // Call the new method
  }
 
  /**
   * Scrolls the view to the category input field.
   */
  scrollToEditSection(): void {
    // Ensure the input element reference is available
    if (this.categoryInputRef) {
      // Use the nativeElement to call scrollIntoView
      this.categoryInputRef.nativeElement.scrollIntoView({
        behavior: 'smooth',
        block: 'start' // Scroll until the top of the element is visible
      });
      // Optionally focus the input field after scrolling
      this.categoryInputRef.nativeElement.focus();
    }
  }
 
 
  // Delete a category
  handleDeleteCategory(caetgoryId: string):void{
    if (window.confirm("Are you sure you want to delete this categoy?")) {
      this.apiService.deleteCategory(caetgoryId).subscribe({
        next:(res:any) =>{
          if (res.status === 200) {
            this.showMessage("Category deleted successfully")
            this.getCategories(); //reload the category
          }
        },
        error:(error) =>{
          this.showMessage(error?.error?.message || error?.message || "Unable to Delete category" + error)
        }
      })
    }
  }
 
  showMessage(message:string){
    this.message = message;
    setTimeout(() =>{
      this.message = ''
    }, 4000)
  }
}
 